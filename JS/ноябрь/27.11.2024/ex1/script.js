var ball = {
	width: 25,
	height: 25,
	posY: 0,
	posX: 0,
	speedX: 3,
	sppedY:3,
	update: function(){
		var ballElem = document.getElementById("ball");
		ballElem.style.top = this.posY + "px";
		ballElem.style.left = this.posX + "px";
	}
}
var arena = {
	width:300,
	height:300,
}

function anim(){
	ball.posX += ball.speedX;

	/*if(ball.posX > arena.width){
		ball.speedX = -ball.speedX;
		ball.posX = arena.width - ball.width;
	}*/
	if(ball.posX >= arena.width || ball.posX <= 0){
		ball.speedX = -ball.speedX;
	}
	
	ball.update();
}
setInterval(anim,20);