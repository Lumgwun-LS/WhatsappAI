// Biz Support AI — Active Session Check & Dynamic Navigation Handler
document.addEventListener('DOMContentLoaded', () => {
    // Check if user has an active Clerk / Awajimaa SSO session
    const hasActiveSession = document.cookie.includes('__session') ||
                             document.cookie.includes('__clerk') ||
                             localStorage.getItem('clerk_user_active') === 'true' ||
                             localStorage.getItem('clerk_session_token') !== null;

    if (hasActiveSession) {
        // Update all "Start with a free Trial" & "Start Free Trial" buttons to "Access Your Dashboard"
        const ctaButtons = document.querySelectorAll('.btn-primary, .glow-btn');
        ctaButtons.forEach(btn => {
            if (btn.textContent.includes('Start') || btn.textContent.includes('Trial') || btn.textContent.includes('Automating')) {
                btn.textContent = 'Access Your Dashboard 🚀';
                btn.href = 'https://bizsupport.awajimaa.com/dashboard';
            }
        });

        // Hide "Sign In" button when user is already logged in
        const signInBtn = document.querySelector('.btn-outline');
        if (signInBtn && signInBtn.textContent.includes('Sign In')) {
            signInBtn.style.display = 'none';
        }
    }
});
