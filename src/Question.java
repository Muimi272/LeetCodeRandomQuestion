public record Question(String questionId, String title, String difficulty, String content, String accepted,
                       String submitted, String acRate) {
    /**
     * Question 构造方法
     *
     * @param questionId 题目 ID
     * @param title      题目标题
     * @param difficulty 题目难度
     * @param content    题目内容
     * @param accepted   提交通过数
     * @param submitted  提交总数
     * @param acRate     提交通过率
     */
    public Question {
    }


    public String toString() {
        return "Question{" +
                "questionId='" + questionId + '\'' +
                ", title='" + title + '\'' +
                ", difficulty='" + difficulty + '\'' +
                ", content='" + content + '\'' +
                ", accepted='" + accepted + '\'' +
                ", submitted='" + submitted + '\'' +
                ", acRate='" + acRate + '\'' +
                '}';
    }
}
