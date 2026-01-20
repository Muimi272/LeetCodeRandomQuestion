import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.time.LocalDateTime;

/**
 * md文件转换工具类
 */
public class LeetCodeMdConverter {
    private static final Pattern PRE_PATTERN = Pattern.compile("<pre[^>]*>([\\s\\S]*?)</pre>", Pattern.CASE_INSENSITIVE);
    private static final Pattern CODE_PATTERN = Pattern.compile("<code[^>]*>([\\s\\S]*?)</code>", Pattern.CASE_INSENSITIVE);

    public static String convert(Question question) {
        String cleanedContent = cleanHtmlContent(question.content());
        String markdown = htmlToMarkdown(cleanedContent);
        return "# " + question.questionId() + ". " + question.title() + "\n\n" +
                "**难度**: " + question.difficulty() + "\n\n" +
                "**通过提交数**: " + question.accepted() + "\n\n" +
                "**总提交数**: " + question.submitted() + "\n\n" +
                "**通过率**: " + question.acRate() + "\n\n" +
                "---\n\n" +
                markdown + "\n\n" +
                "---\n" +
                "*生成时间: " + LocalDateTime.now() + "*\n";
    }

    /**
     * 解码 HTML实体
     */
    private static String cleanHtmlContent(String content) {
        if (content == null || content.isEmpty()) {
            return "";
        }
        return content.replace("&lt;", "<")
                .replace("&gt;", ">")
                .replace("&amp;", "&")
                .replace("&quot;", "\"")
                .replace("&#39;", "'")
                .replace("&nbsp;", " ");
    }

    private static String htmlToMarkdown(String html) {
        if (html == null || html.isEmpty()) {
            return "";
        }

        String result = html;

        result = processCodeBlocks(result);

        result = result.replaceAll("<h1[^>]*>", "\n# ").replaceAll("</h1>", "\n\n");
        result = result.replaceAll("<h2[^>]*>", "\n## ").replaceAll("</h2>", "\n\n");
        result = result.replaceAll("<h3[^>]*>", "\n### ").replaceAll("</h3>", "\n\n");

        result = result.replaceAll("<p[^>]*>", "\n").replaceAll("</p>", "\n\n");

        result = result.replaceAll("<strong[^>]*>", "**").replaceAll("</strong>", "**");
        result = result.replaceAll("<b[^>]*>", "**").replaceAll("</b>", "**");
        result = result.replaceAll("<em[^>]*>", "*").replaceAll("</em>", "*");
        result = result.replaceAll("<i\\b[^>]*>", "*").replaceAll("</i>", "*");

        result = result.replaceAll("<code[^>]*>", "`").replaceAll("</code>", "`");

        result = result.replaceAll("<ul[^>]*>", "\n").replaceAll("</ul>", "\n");
        result = result.replaceAll("<ol[^>]*>", "\n").replaceAll("</ol>", "\n");
        result = result.replaceAll("<li[^>]*>", "* ").replaceAll("</li>", "\n");

        result = result.replaceAll("<br\\s*/?>", "\n").replaceAll("<br>", "\n");
        result = result.replaceAll("<sup>", "^").replaceAll("</sup>", "");
        result = replaceLinks(result);

        result = result.replaceAll("<span[^>]*style=\"[^\"]*opacity: 0[^\"]*\"[^>]*>.*?</span>", "");
        result = result.replaceAll("<div[^>]*class=\"[^\"]*example-block[^\"]*\"[^>]*>", "\n");
        result = result.replaceAll("<div[^>]*class=\"[^\"]*example[^\"]*\"[^>]*>", "\n");
        result = result.replaceAll("<span[^>]*class=\"[^\"]*example-io[^\"]*\"[^>]*>", "").replaceAll("</span>", "");
        result = result.replaceAll("<strong[^>]*class=\"[^\"]*example[^\"]*\"[^>]*>", "\n**").replaceAll("</strong>", "**\n");

        result = result.replaceAll("\\n{4,}", "\n\n");
        result = result.replaceAll("\\s+\\n", "\n");
        result = result.replaceAll("\\n\\s+", "\n");

        result = result.replace("** ", "**").replace("****", "").replace("：**", "：** ");

        result = result.replace("**示例 1", "\n**示例 1");

        return result.trim();
    }

    private static String processCodeBlocks(String html) {
        Matcher m = PRE_PATTERN.matcher(html);
        StringBuilder sb = new StringBuilder();

        while (m.find()) {
            String preContent = m.group(1);
            Matcher codeMatcher = CODE_PATTERN.matcher(preContent);
            preContent = codeMatcher.replaceAll("`$1`");

            preContent = preContent.replaceAll("<b[^>]*>", "**").replaceAll("</b>", "**");
            preContent = preContent.replaceAll("<strong[^>]*>", "**").replaceAll("</strong>", "**");
            preContent = preContent.replace("**输入:**", "输入:");
            preContent = preContent.replace("**解释:**", "解释:");
            preContent = preContent.replace("**输出:**", "输出:");
            preContent = preContent.replace("**输入：**", "输入:");
            preContent = preContent.replace("**解释：**", "解释:");
            preContent = preContent.replace("**输出：**", "输出:");

            preContent = preContent.replaceAll("<[^>]+>", "");

            preContent = preContent.replace("</div>", "");
            preContent = preContent.replace(" **", "**");
            preContent = preContent.replace("** ", "**");
            preContent = preContent.replace(" ** ", "**");

            preContent = preContent.trim();

            String replacement = "\n```\n" + preContent + "\n```\n\n";
            m.appendReplacement(sb, Matcher.quoteReplacement(replacement));
        }
        m.appendTail(sb);
        return sb.toString();
    }

    /**
     * 提取链接
     */
    private static String replaceLinks(String html) {
        Pattern linkPattern = Pattern.compile("<a\\s+[^>]*href\\s*=\\s*[\"']([^\"']*)[\"'][^>]*>([^<]*)</a>", Pattern.CASE_INSENSITIVE);
        Matcher m = linkPattern.matcher(html);
        StringBuilder sb = new StringBuilder();
        while (m.find()) {
            String url = m.group(1);
            String text = m.group(2);
            m.appendReplacement(sb, "[" + text + "](" + url + ")");
        }
        m.appendTail(sb);
        return sb.toString();
    }

    public static void saveToFile(String markdown, String filePath) throws IOException {
        java.io.File file = new java.io.File(filePath);
        if (file.getParentFile().mkdirs()) {
            Main.log("已创建目录: " + file.getParentFile().getAbsolutePath());
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(markdown);
        }
    }
}
