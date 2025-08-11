const stripe = Stripe('pk_test_51Rt4TuAiYYoJRSBMwWXIcuiGWRgsHpM4mL0X8kcf1Esczaj7CYCEfBZ6COKFq48Ry50Kr5NPZ1crQhyaBZvpxrvE0034I7ClSc');
const paymentButton = document.querySelector('#paymentButton');

paymentButton.addEventListener('click', () => {
 stripe.redirectToCheckout({
   sessionId: sessionId
 })
});