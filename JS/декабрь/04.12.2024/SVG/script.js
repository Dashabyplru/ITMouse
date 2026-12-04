var svg = document.getElementById("svg");
//var sky = document.createElementNS('http://www.w3.org/2000/svg',"rect");
const court = document.createElementNS('http://www.w3.org/2000/svg',"rect");
court.setAttribute("width","600");
court.setAttribute("height","400");
court.setAttribute("fill","green")
svg.appendChild(court);

const leftPaddle = document.createElementNS('http://www.w3.org/2000/svg',"rect");
leftPaddle.setAttribute("width","10");
leftPaddle.setAttribute("height","80");
leftPaddle.setAttribute("fill","blue");
leftPaddle.setAttribute("x","0");
leftPaddle.setAttribute("y","0");
svg.appendChild(leftPaddle);

const ball = document.createElementNS('http://www.w3.org/2000/svg',"circle");
ball.setAttribute("r","7.5");
ball.setAttribute("fill","red");
ball.setAttribute("cx","300");
ball.setAttribute("cy","200");
svg.appendChild(ball);

const rightPaddle = document.createElementNS('http://www.w3.org/2000/svg',"rect");
rightPaddle.setAttribute("width","10");
rightPaddle.setAttribute("height","80");
rightPaddle.setAttribute("fill","red");
rightPaddle.setAttribute("x","590");
rightPaddle.setAttribute("y","0");
svg.appendChild(rightPaddle);

const scoreDisplay = document.getElementById('score');
const startButton = document.getElementById('startButton');
const courtWidth = 600;
const courtHeight = 400;
const paddleHeight = 80;
let ballX = courtWidth / 2;
let ballY = courtHeight / 2;
let ballSpeedX = 0;
let ballSpeedY = 0;
let leftScore = 0;
let rightScore = 0;
let gameInterval;
let leftPaddleSpeed = 0;
let rightPaddleSpeed = 0;
let isGame = false;

document.addEventListener('keydown', (event) => {
    if (event.key === 'Shift') leftPaddleSpeed = -4;
    if (event.key === 'Control') leftPaddleSpeed = 4;
    if (event.key === 'ArrowUp') rightPaddleSpeed = -4;
    if (event.key === 'ArrowDown') rightPaddleSpeed = 4;
});

document.addEventListener('keyup', (event) => {
    if (event.key === 'Shift' || event.key === 'Control') leftPaddleSpeed = 0;
    if (event.key === 'ArrowUp' || event.key === 'ArrowDown') rightPaddleSpeed = 0;
});

function resetGame() {
    ballX = courtWidth / 2;
    ballY = courtHeight / 2;
    ball.setAttribute("cx", `${ballX}px`);
    ball.setAttribute("cy", `${ballY}px`);
    ballSpeedX = Math.random() < 0.5 ? -2 : 2;
    ballSpeedY = (Math.random() - 0.5) * 2;
    scoreDisplay.innerText = `Левый(Blue): ${leftScore} | Правый(Red): ${rightScore}`;
}

function startGame(){
        resetGame();
        if(gameInterval){
            clearInterval(gameInterval);
        }
        isGame = true;
        gameInterval = setInterval(updateGame, 20);
    }

function startBall() {
    ballX = courtWidth / 2;
    ballY = courtHeight / 2;
    ballSpeedX = Math.random() < 0.5 ? -2 : 2;
    ballSpeedY = (Math.random() - 0.5) * 2;
}

function updateGame() {
    // Update paddles position
    const leftPaddleY = parseInt(leftPaddle.getAttribute("y") || 0) + leftPaddleSpeed;
    const rightPaddleY = parseInt(rightPaddle.getAttribute("y") || 0) + rightPaddleSpeed;
    leftPaddle.setAttribute("y", Math.max(0, Math.min(courtHeight - paddleHeight, leftPaddleY)) + 'px');
    rightPaddle.setAttribute("y", Math.max(0, Math.min(courtHeight - paddleHeight, rightPaddleY)) + 'px');

    // Update ball position
    ballX += ballSpeedX;
    ballY += ballSpeedY;

    // Ball collision with paddles
    if (ballX <= 13.5 && ballY + 7.5 >= leftPaddleY && ballY <= leftPaddleY + paddleHeight) {
        ballSpeedX = -ballSpeedX;
    }
    if (ballX >= courtWidth - 17.5 && ballY + 7.5 >= rightPaddleY && ballY <= rightPaddleY + paddleHeight) {
        ballSpeedX = -ballSpeedX;
    }

    // Ball collision with top and bottom
    if (ballY <= 7.5 || ballY >= courtHeight - 7.5) {
        ballSpeedY = -ballSpeedY;
    }

    // Goal detection
    if (ballX <= 7.5) {
        rightScore++;
        clearInterval(gameInterval);
        //resetGame();

    }   
    else if (ballX >= courtWidth - 7.5) {
        leftScore++;
        isGame = false;
        clearInterval(gameInterval);
        //resetGame();
    }
    

    ball.setAttribute("cx", `${ballX}px`);
    ball.setAttribute("cy", `${ballY}px`);
}
startButton.addEventListener('click', () => {
    resetGame();
    startBall();
    startGame();
});

