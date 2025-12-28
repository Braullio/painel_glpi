fetch('/api/chamados')
  .then(r => r.json())
  .then(data => {
    const ul = document.getElementById('chamados');
    data.forEach(c => {
      const li = document.createElement('li');
      li.innerText = `${c.id} - ${c.titulo} (${c.status})`;
      ul.appendChild(li);
    });
  });
