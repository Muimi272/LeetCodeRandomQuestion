import java.io.IOException;
import java.time.LocalDateTime;

public class LCQGetter {
    public static void getQuestion() {
        try {
            Main.log("========");
            Main.log("当前使用的JRE:" + System.getProperty("java.home"));
            LeetCodeRandomQuestion leetCodeRandomQuestion = new LeetCodeRandomQuestion();
            Question question = leetCodeRandomQuestion.getRandomQuestion();
            String md = LeetCodeMdConverter.convert(question);
            String filePath = "./leetcode/" + question.questionId() + "_" + question.title() + ".md";
            LeetCodeMdConverter.saveToFile(md, filePath);
            String log = "已生成文件: " + filePath + "\n生成时间: " + LocalDateTime.now();
            Main.log(log);
            Main.log("========");
        } catch (IOException e) {
            Main.log("Error: " + e.getMessage());
        }
    }
}
