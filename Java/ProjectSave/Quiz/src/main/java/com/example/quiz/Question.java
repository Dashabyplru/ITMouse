package com.example.quiz;

public class Question {
    private String question;
    private String rightAnswer;
    private String[] answer;
    Question(String question, String rightAnswer, String[] answer){
        this.question = question;
        this.rightAnswer = rightAnswer;
        this.answer = answer;
    }

    public String getQuestion() {
        return question;
    }

    public String getRightAnswer() {
        return rightAnswer;
    }

    public String[] getAnswer() {
        return answer;
    }
    public void setQuestion(String question){
        this.question = question;
    }
    public void setRightAnswer(String rightAnswer){
        this.rightAnswer = rightAnswer;
    }
    public void setAnswer(String[] answer){
        this.answer = answer;
    }
}
