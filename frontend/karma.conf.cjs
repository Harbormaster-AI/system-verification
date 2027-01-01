module.exports = function(config) {
  config.set({
    frameworks: ['jasmine'],
    plugins: [require('karma-jasmine'), require('karma-chrome-launcher'), require('karma-jasmine-html-reporter'), require('karma-coverage')],
    reporters: ['progress'],
    browsers: ['ChromeHeadlessNoSandbox'],
    customLaunchers: {
      ChromeHeadlessNoSandbox: {
        base: 'ChromeHeadless',
        flags: [...new Set(['--no-sandbox', '--disable-dev-shm-usage', ...JSON.parse(process.env.HM_CHROMIUM_ARGS || '[]')])]
      }
    },
    singleRun: true
  });
};
