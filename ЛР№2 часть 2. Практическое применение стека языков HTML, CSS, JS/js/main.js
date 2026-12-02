(function(){
  var page=document.body.dataset.page;
  var menu=document.querySelector('.menu'),glow=menu.querySelector('.glow'),links=[].slice.call(menu.querySelectorAll('a'));
  var activeLink=links.filter(function(a){return a.getAttribute('href')===page+'.html'})[0]||links[0];
  activeLink.classList.add('active');
  function moveGlow(a){glow.style.height=a.offsetHeight+'px';glow.style.transform='translateY('+(a.offsetTop-10)+'px)'}
  links.forEach(function(a,i){
    a.style.transitionDelay=(i*80)+'ms,'+(i*80)+'ms,0s,0s';
    a.addEventListener('mouseenter',function(){moveGlow(a)});
    a.addEventListener('focus',function(){moveGlow(a)});
  });
  menu.addEventListener('mouseleave',function(){moveGlow(activeLink)});
  moveGlow(activeLink);
  requestAnimationFrame(function(){menu.classList.add('ready');setTimeout(function(){links.forEach(function(a){a.style.transitionDelay='0s'})},900)});
  window.addEventListener('resize',function(){moveGlow(activeLink)});

  var typ=document.querySelector('[data-typing]');
  if(typ){var txt=typ.dataset.typing,i=0;(function step(){typ.textContent=txt.slice(0,i++);if(i<=txt.length)setTimeout(step,45)})()}

  var top=document.getElementById('top');
  top.addEventListener('mousemove',function(e){top.style.setProperty('--mx',(e.clientX-top.getBoundingClientRect().left)+'px')});

  function animateIn(el){
    el.classList.add('in');
    el.querySelectorAll('.bar u').forEach(function(b){b.style.width=b.dataset.level+'%'});
    el.querySelectorAll('[data-count]').forEach(function(n){
      var to=+n.dataset.count,t0=performance.now();
      (function f(t){var p=Math.min((t-t0)/1200,1);n.textContent=Math.round(to*(1-Math.pow(1-p,3)));if(p<1)requestAnimationFrame(f)})(t0);
    });
  }
  var items=document.querySelectorAll('.reveal');
  if('IntersectionObserver' in window){
    var io=new IntersectionObserver(function(es){es.forEach(function(e){if(e.isIntersecting){animateIn(e.target);io.unobserve(e.target)}})},{threshold:.15});
    items.forEach(function(el){io.observe(el)});
  }else items.forEach(animateIn);
})();
