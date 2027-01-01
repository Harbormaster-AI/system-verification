const fs = require('node:fs');
const os = require('node:os');
const path = require('node:path');
const {spawnSync} = require('node:child_process');

async function main() {
  const candidates = [
    process.env.CHROME_BIN,
    '/usr/bin/google-chrome', '/usr/bin/google-chrome-stable', '/usr/bin/chromium', '/usr/bin/chromium-browser',
    '/Applications/Google Chrome.app/Contents/MacOS/Google Chrome',
    path.join(process.env.PROGRAMFILES || 'C:\\Program Files', 'Google/Chrome/Application/chrome.exe'),
    path.join(process.env['PROGRAMFILES(X86)'] || 'C:\\Program Files (x86)', 'Google/Chrome/Application/chrome.exe')
  ].filter(Boolean);
  let chrome = candidates.find(file => fs.existsSync(file));
  let chromiumArgs = [];
  let chromiumTemp;
  if (!chrome) {
    if (process.platform === 'linux') {
      chromiumTemp = fs.mkdtempSync(path.join(os.tmpdir(), 'harbormaster-chromium-'));
      process.env.TMPDIR = chromiumTemp;
      try {
        const chromium = require('@sparticuz/chromium');
        chromiumArgs = chromium.args.filter(flag => ['--single-process', '--no-zygote', '--disable-setuid-sandbox'].includes(flag));
        chrome = await chromium.executablePath();
        fs.chmodSync(chrome, 0o755);
      } catch (error) {
        fs.rmSync(chromiumTemp, {recursive: true, force: true});
        throw error;
      }
    } else {
      const {Browser, detectBrowserPlatform, install, resolveBuildId} = await import('@puppeteer/browsers');
      const cacheDir = path.join(os.homedir(), '.cache', 'harbormaster-chrome');
      const platform = detectBrowserPlatform();
      if (!platform) throw new Error('Cannot determine the Chrome download platform.');
      const buildId = await resolveBuildId(Browser.CHROME, platform, 'stable');
      chrome = (await install({browser: Browser.CHROME, buildId, cacheDir})).executablePath;
    }
  }
  try {
    const result = spawnSync(process.execPath, [require.resolve('@angular/cli/bin/ng.js'), 'test', '--watch=false'], {
      stdio: 'inherit', env: {...process.env, CHROME_BIN: chrome, HM_CHROMIUM_ARGS: JSON.stringify(chromiumArgs)}
    });
    if (result.error) throw result.error;
    process.exitCode = result.status ?? 1;
  } finally {
    if (chromiumTemp) fs.rmSync(chromiumTemp, {recursive: true, force: true});
  }
}

main().catch(error => { console.error(error); process.exitCode = 1; });
