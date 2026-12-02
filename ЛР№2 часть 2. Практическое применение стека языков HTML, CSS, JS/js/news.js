(function(){
  var box=document.getElementById('news');
  fetch('data/news.txt').then(function(r){if(!r.ok)throw 0;return r.text()}).then(function(t){
    var rows=t.split('\n').filter(function(l){return l.trim()});
    box.innerHTML='';
    rows.forEach(function(l,i){
      var p=l.split('|'),a=document.createElement('article');
      var time=document.createElement('time'),h=document.createElement('h3'),pp=document.createElement('p');
      time.textContent=p[0];h.textContent=p[1];pp.textContent=p[2]||'';
      a.append(time,h,pp);a.style.cssText='opacity:0;transform:translateX(-20px);transition:all .6s '+(i*.15)+'s';
      box.appendChild(a);
      requestAnimationFrame(function(){requestAnimationFrame(function(){a.style.opacity=1;a.style.transform='none'})});
    });
  }).catch(function(){box.innerHTML='<p class="muted">Не удалось прочитать data/news.txt. Откройте сайт через локальный сервер (например, php -S localhost:8000), а не двойным щелчком по файлу.</p>'});
})();
