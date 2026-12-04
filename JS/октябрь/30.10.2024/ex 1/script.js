const field = document.getElementById('field');
const ball = document.getElementById('ball');

field.addEventListener('click', (event) => {
    
    const clickX = event.clientX;
    const clickY = event.clientY;

    const ballSize = ball.offsetWidth;

    let newX = clickX - ballSize / 2;
    let newY = clickY - ballSize / 2;

    if (newX < 0) newX = 0;
    if (newY < 0) newY = 0;
    
    ball.style.transform = `translate(${newX}px , ${newY}px)`; 
});
