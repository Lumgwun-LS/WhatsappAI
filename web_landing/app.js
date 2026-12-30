// Biz Support AI — Expressive Scroll Reveal & Animation Observer
document.addEventListener('DOMContentLoaded', () => {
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
