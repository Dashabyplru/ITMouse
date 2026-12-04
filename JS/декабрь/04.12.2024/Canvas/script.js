const canvas = document.getElementById('CVA');
    const ctx = canvas.getContext('2d');

    const WIDTH = canvas.width;
    const HEIGHT = canvas.height;

    const PADDLE_WIDTH = 10;
    const PADDLE_HEIGHT = 80;
    const BALL_RADIUS = 10;

    let leftPaddleY = (HEIGHT - PADDLE_HEIGHT) / 2;
    let rightPaddleY = (HEIGHT - PADDLE_HEIGHT) / 2;
    let ballX = WIDTH / 2;
    let ballY = HEIGHT / 2;
    let ballSpeedX = 0;
    let ballSpeedY = 0;

    let leftScore = 0;
    let rightScore = 0;
    let gameRunning = false;

    function draw() {
        ctx.clearRect(0, 0, WIDTH, HEIGHT);

        ctx.fillStyle = 'green';
        ctx.fillRect(0, 0, WIDTH, HEIGHT);

        // Ракетки
        ctx.fillStyle = 'blue';
        ctx.fillRect(0, leftPaddleY, PADDLE_WIDTH, PADDLE_HEIGHT);
        ctx.fillStyle = 'red';
        ctx.fillRect(WIDTH - PADDLE_WIDTH, rightPaddleY, PADDLE_WIDTH, PADDLE_HEIGHT);

        // Мяч
        ctx.fillStyle = 'red';
        ctx.beginPath();
        ctx.arc(ballX, ballY, BALL_RADIUS, 0, Math.PI * 2);
        ctx.fill();

        // Очки
        ctx.fillStyle = 'black';
        ctx.font = '20px Arial';
        ctx.fillText(`Левый: ${leftScore} - Правый: ${rightScore}`, WIDTH / 2 - 50, 20);
    }

    function resetBall() {
        ballX = WIDTH / 2;
        ballY = HEIGHT / 2;
        ballSpeedX = Math.random() < 0.5 ? -4 : 4; // случайное направление
        ballSpeedY = Math.random() * 4 - 2; // случайный угол
    }

    function update() {
        if (!gameRunning) return;

        ballX += ballSpeedX;
        ballY += ballSpeedY;

        // Отскок от верхней и нижней стенки
        if (ballY - BALL_RADIUS <= 0 || ballY + BALL_RADIUS >= HEIGHT) {
            ballSpeedY = -ballSpeedY;
        }

        // Отскок от ракеток
        if (ballX - BALL_RADIUS <= PADDLE_WIDTH && ballY > leftPaddleY && ballY < leftPaddleY + PADDLE_HEIGHT) {
            ballSpeedX = -ballSpeedX;
        }
        if (ballX + BALL_RADIUS >= WIDTH - PADDLE_WIDTH && ballY > rightPaddleY && ballY < rightPaddleY + PADDLE_HEIGHT) {
            ballSpeedX = -ballSpeedX;
        }

        // Голы
        if (ballX - BALL_RADIUS <= 0) {
            rightScore++;
            gameRunning = false;
            resetBall();
            ballX = BALL_RADIUS; // ставим мяч у стены
        }
        if (ballX + BALL_RADIUS >= WIDTH) {
            leftScore++;
            gameRunning = false;
            resetBall();
            ballX = WIDTH - BALL_RADIUS; // ставим мяч у стены
        }

        draw();
    }

    function gameLoop() {
        update();
        requestAnimationFrame(gameLoop);
    }

    document.getElementById('startButton').addEventListener('click', () => {
        if (!gameRunning) {
            gameRunning = true;
            resetBall();
            gameLoop();
        }
    });

    window.addEventListener('keydown', (event) => {
        switch (event.key) {
            case 'Shift':
                leftPaddleY -= 20; // движение вверх
                break;
            case 'Control':
                leftPaddleY += 20; // движение вниз
                break;
            case 'ArrowUp':
                rightPaddleY -= 20; // движение вверх
                break;
            case 'ArrowDown':
                rightPaddleY += 20; // движение вниз
                break;
        }
        
        // Ограничение движения ракеток в пределах поля
        leftPaddleY = Math.max(0, Math.min(HEIGHT - PADDLE_HEIGHT, leftPaddleY));
        rightPaddleY = Math.max(0, Math.min(HEIGHT - PADDLE_HEIGHT, rightPaddleY));
        
        draw();
    });

