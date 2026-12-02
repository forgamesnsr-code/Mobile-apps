(function(){
  var root=document.getElementById('slider'),wrap=document.getElementById('slides'),dots=document.getElementById('dots'),cap=document.getElementById('caption'),btn=document.getElementById('play');
  var imgs=[],cur=0,timer=null,playing=true;
  function show(n){
    cur=(n+imgs.length)%imgs.length;
    imgs.forEach(function(im,i){im.classList.toggle('on',i===cur)});
    [].forEach.call(dots.children,function(d,i){d.classList.toggle('on',i===cur)});
    cap.textContent=imgs[cur].alt;
  }
  function start(){stop();if(playing)timer=setInterval(function(){show(cur+1)},4000)}
  function stop(){clearInterval(timer)}
  fetch('data/photos.txt').then(function(r){return r.text()}).catch(function(){
    return [1,2,3,4,5].map(function(i){return 'img/photo'+i+'.svg|Кадр '+i}).join('\n');
  }).then(function(t){
    t.split('\n').filter(Boolean).forEach(function(l,i){
      var p=l.split('|'),im=new Image();im.src=p[0];im.alt=p[1];wrap.appendChild(im);imgs.push(im);
      var d=document.createElement('button');d.setAttribute('aria-label','Слайд '+(i+1));d.onclick=function(){show(i);start()};dots.appendChild(d);
    });
    show(0);start();
  });
  root.querySelector('.prev').onclick=function(){show(cur-1);start()};
  root.querySelector('.next').onclick=function(){show(cur+1);start()};
  root.addEventListener('keydown',function(e){if(e.key==='ArrowLeft'){show(cur-1);start()}if(e.key==='ArrowRight'){show(cur+1);start()}});
  root.addEventListener('mouseenter',stop);root.addEventListener('mouseleave',start);
  btn.onclick=function(){playing=!playing;btn.textContent=playing?'Пауза':'Играть';playing?start():stop()};
})();
