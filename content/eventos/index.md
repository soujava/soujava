---
title: Eventos
date: 2011-06-07
tags: []
layout: page
---

<h2 class="wp-block-heading">Próximos eventos</h2>

<iframe src="https://app.heysummit.com/accounts/embeds/upcoming-events/?h=9eZqnE9S" id="hs-embed-upcomingevents-9eZqnE9S" width="100%" frameborder="0" scrolling="no" style="overflow: hidden;"></iframe>

<h2 class="wp-block-heading">Eventos passados</h2>

<iframe src="https://app.heysummit.com/accounts/embeds/past-events/?h=9eZqnE9S" id="hs-embed-pastevents-9eZqnE9S" width="100%" frameborder="0" scrolling="no" style="overflow: hidden;"></iframe>

<script>
  window.addEventListener("DOMContentLoaded", (event) => {
    const upcoming_iframe = document.getElementById("hs-embed-upcomingevents-9eZqnE9S");
    window.addEventListener('message', function(event) {
      if (event.data.source !== 'hs-embed-upcomingevents-9eZqnE9S') return;
      if (event.data.height) { upcoming_iframe.style.height = event.data.height + 'px'; }
      if (event.data.scrollToTop) { window.scrollTo(\{top: upcoming_iframe.getBoundingClientRect().top, behavior: "smooth"}); }
    }, false);

    const pastevents_iframe = document.getElementById("hs-embed-pastevents-9eZqnE9S");
    window.addEventListener('message', function(event) {
      if (event.data.source !== 'hs-embed-pastevents-9eZqnE9S') return;
      if (event.data.height) { pastevents_iframe.style.height = event.data.height + 'px'; }
    }, false);
  });
</script>

<h2 class="wp-block-heading">Meetups Oficiais</h2>

<ul>
  <li><a href="https://www.meetup.com/soujava/" target="_blank" rel="noopener noreferrer">Meetup SouJava São Paulo</a></li>
  <li><a href="https://www.meetup.com/soujavacampinas/" target="_blank" rel="noopener noreferrer">Meetup SouJava Campinas</a></li>
  <li><a href="https://www.meetup.com/soujavabrasilia/" target="_blank" rel="noopener noreferrer">Meetup SouJava Brasília</a></li>
</ul>

<a href="/eventos/justjava-2012/">JustJava 2012 – 18 e 19 de maio, São Paulo</a>

<a title="JustJava 2011" href="/eventos/justjava-2011/">JustJava 2011 – 13 e 14 de maio, São Paulo</a>

---
### Comentários Antigos (WordPress)

> **Marco Carrasco** (June 7, 2011 at 11:14 am)
>
> Muito interessante para quem está começando na área! Assim podemos ver que podemos ir mais além ainda do que imaginamos em relação a melhorias de software!


