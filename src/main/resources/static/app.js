const byId = name => document.getElementById(name);
const error = text => { byId('error').textContent = text; };
async function request(url) { const response = await fetch(url); if (!response.ok) throw new Error('Request failed: ' + response.status); return response.json(); }
async function search() {
  try {
    const entity = byId('entity').value;
    const query = byId('query').value;
    const results = await request('/search?entity=' + encodeURIComponent(entity) + '&q=' + encodeURIComponent(query));
    byId('results').replaceChildren();
    results.forEach(row => {
      const item = document.createElement('li'); const button = document.createElement('button');
      button.textContent = row.name || row.title || row.graphId || entity;
      button.onclick = async () => { try { byId('details').textContent = JSON.stringify(await request(row._links.self), null, 2); } catch (failure) { error(failure.message); } };
      item.append(button); byId('results').append(item);
    });
    error('');
  } catch (failure) { error(failure.message); }
}
async function graph() {
  try {
    const data = await request('/graph'); byId('links').textContent = JSON.stringify(data, null, 2);
    if (window.d3) {
      const svg = d3.select('#graph').selectAll('svg').data([null]).join('svg');
      svg.selectAll('line').data(data.links).join('line').attr('class','link')
        .attr('x1', d => 20 + d.source * 60).attr('y1', 60).attr('x2', d => 20 + d.target * 60).attr('y2', 140);
      svg.selectAll('circle').data(data.nodes).join('circle').attr('class','node')
        .attr('cx', (d,i) => 20 + i * 60).attr('cy', (d,i) => i % 2 ? 140 : 60).attr('r', 8);
    }
  } catch (failure) { error(failure.message); }
}
request('/entities').then(labels => { labels.forEach(label => { const option = document.createElement('option'); option.value = label; option.textContent = label; byId('entity').append(option); }); search(); graph(); }).catch(failure => error(failure.message));
byId('search').onsubmit = event => { event.preventDefault(); search(); };
