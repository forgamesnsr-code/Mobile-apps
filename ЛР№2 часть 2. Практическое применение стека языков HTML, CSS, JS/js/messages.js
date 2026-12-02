(function(){
  var form=document.getElementById('msgForm'),st=document.getElementById('status'),list=document.getElementById('msgList'),cnt=document.getElementById('count');
  form.text.addEventListener('input',function(){cnt.textContent=form.text.value.length+' / 500'});
  function render(rows){
    list.innerHTML='';
    if(!rows.length){list.innerHTML='<p class="muted">Пока пусто. Напишите первым.</p>';return}
    rows.slice(-8).reverse().forEach(function(l){
      var p=l.split('|'),a=document.createElement('article'),b=document.createElement('b'),t=document.createElement('time'),m=document.createElement('p');
      b.textContent=p[1];t.textContent=p[0];m.textContent=p.slice(2).join('|');a.append(b,t,m);list.appendChild(a);
    });
  }
  function load(){
    fetch('data/messages.txt?'+Date.now()).then(function(r){if(!r.ok)throw 0;return r.text()})
      .then(function(t){render(t.split('\n').filter(function(l){return l.trim()}))})
      .catch(function(){list.innerHTML='<p class="muted">Файл обращений недоступен. Запустите сайт через PHP-сервер.</p>'});
  }
  form.addEventListener('submit',function(e){
    e.preventDefault();
    var fd=new FormData(form),b=form.querySelector('button');
    b.disabled=true;st.className='status';st.textContent='Отправляю…';
    fetch('php/save.php',{method:'POST',body:fd}).then(function(r){return r.json()}).then(function(j){
      if(!j.ok)throw new Error(j.error);
      st.className='status ok';st.textContent='Обращение сохранено. Спасибо!';
      form.reset();cnt.textContent='0 / 500';load();
    }).catch(function(err){
      st.className='status err';
      st.textContent=(err&&err.message&&err.message.indexOf('JSON')<0&&err.message!=='Failed to fetch')?err.message:'Не удалось отправить: запустите сайт через PHP-сервер (php -S localhost:8000).';
    }).finally(function(){b.disabled=false});
  });
  load();
})();
