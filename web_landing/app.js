// Biz Support AI — Expressive Scroll Reveal & Animation Observer
document.addEventListener('DOMContentLoaded', () => {
    // Clerk sends visitors back with ?signed_in=1 (see redirect_url on the auth links)
    const url = new URL(window.location.href);
    if (url.searchParams.has('signed_in')) {
        document.getElementById('signed-in-notice').hidden = false;
        url.searchParams.delete('signed_in');
        window.history.replaceState(null, '', url);
    }

    document.documentElement.classList.add('anim-ready');

    const observerOptions = {
        root: null,
        rootMargin: '0px 0px -50px 0px',
        threshold: 0.12
    };

    const animateOnScroll = new IntersectionObserver((entries, observer) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                entry.target.classList.add('anim-active');
                observer.unobserve(entry.target);
            }
        });
    }, observerOptions);

    // Observe all elements with anim-trigger class
    const animatableElements = document.querySelectorAll('.anim-trigger');
    animatableElements.forEach(el => animateOnScroll.observe(el));
});
