import javax.swing.*;
import java.net.*;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class LeetCodeRandomQuestion {
    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/89.0.4389.90 Safari/537.36";
    private static final String randomQuestionURLString = "https://leetcode.cn/problems/random-one-question";
    private static final String startFlag = "<script id=\"__NEXT_DATA__\" type=\"application/json\">";
    private static final String endFlag = "</script>";
    private final URL randomQuestionURL;

    public LeetCodeRandomQuestion() throws IOException {
        this.randomQuestionURL = new URL(randomQuestionURLString);
        System.setProperty("http.proxyHost", "127.0.0.1");
        System.setProperty("http.proxyPort", "7890");
        System.setProperty("https.proxyHost", "127.0.0.1");
        System.setProperty("https.proxyPort", "7890");
    }

    public Question getRandomQuestion() throws IOException {
        String json = getJSON(getRandomQuestionHTML());
        String questionID = getJsonStringValue(json, "questionId");
        String title = getJsonStringValue(json, "translatedTitle");
        String content = getJsonStringValue(json, "translatedContent");
        String difficulty = getJsonStringValue(json, "difficulty");
        String stats = getJsonStringValue(json, "stats");
        String accepted = getJsonStringValue(stats, "totalAcceptedRaw");
        String submitted = getJsonStringValue(stats, "totalSubmissionRaw");
        String acRate = getJsonStringValue(stats, "acRate");
        Main.log("题目ID: " + questionID);
        Main.log("题目标题: " + title);
        Main.log("题目难度: " + difficulty);
        difficulty = switch (difficulty) {
            case "Easy" -> "简单";
            case "Medium" -> "中等";
            case "Hard" -> "困难";
            default -> "未知";
        };
        return new Question(questionID, title, difficulty, content, accepted, submitted, acRate);
    }

    private String getRandomQuestionHTML() throws IOException {
        HttpURLConnection randomQuestionURLConnection = (HttpURLConnection) randomQuestionURL.openConnection();
        randomQuestionURLConnection.setRequestMethod("GET");
        randomQuestionURLConnection.setRequestProperty("User-Agent", USER_AGENT);
        randomQuestionURLConnection.setConnectTimeout(5000);
        String response = randomQuestionURLConnection.getResponseMessage();
        if (response.equals("OK")) {
            Main.log("已获取随机题目");
            InputStream inputStream = randomQuestionURLConnection.getInputStream();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
            StringBuilder stringBuilder = new StringBuilder();
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                stringBuilder.append(line);
            }
            bufferedReader.close();
            inputStream.close();
            randomQuestionURLConnection.disconnect();
            return stringBuilder.toString();
        } else {
            return response;
        }
    }

    private String getJSON(String html) {
        int startIndex = html.indexOf(startFlag);
        int endIndex = html.indexOf(endFlag, startIndex + startFlag.length());
        if (startIndex != -1 && endIndex != -1) {
            return html.substring(startIndex + startFlag.length(), endIndex);
        } else {
            return "questionId:-1";
        }
    }

    private String getJsonStringValue(String json, String key) {
        String keyStr = "\"" + key + "\":";
        int keyStart = json.indexOf(keyStr);
        if (keyStart == -1) return "";

        int valueStart = keyStart + keyStr.length();
        while (valueStart < json.length() && Character.isWhitespace(json.charAt(valueStart))) {
            valueStart++;
        }
        if (valueStart >= json.length() || json.charAt(valueStart) != '"') {
            int valueEnd = valueStart;
            while (valueEnd < json.length() &&
                    json.charAt(valueEnd) != ',' &&
                    json.charAt(valueEnd) != '}') {
                valueEnd++;
            }
            String value = json.substring(valueStart, valueEnd).trim();
            if (value.startsWith("\"") && value.endsWith("\"")) {
                value = value.substring(1, value.length() - 1);
            }
            return unescapeJsonString(value);
        }

        valueStart++;
        int valueEnd = findJsonStringEnd(json, valueStart);

        if (valueEnd <= valueStart) return "";

        String value = json.substring(valueStart, valueEnd);
        return unescapeJsonString(value);
    }

    private int findJsonStringEnd(String json, int start) {
        boolean escaped = false;
        for (int i = start; i < json.length(); i++) {
            char c = json.charAt(i);

            if (escaped) {
                escaped = false;
                continue;
            }

            if (c == '\\') {
                escaped = true;
                continue;
            }

            if (c == '"') {
                return i;
            }
        }
        return json.length();
    }

    private String unescapeJsonString(String jsonString) {
        if (jsonString == null || jsonString.isEmpty()) {
            return jsonString;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < jsonString.length(); i++) {
            char c = jsonString.charAt(i);

            if (c == '\\' && i + 1 < jsonString.length()) {
                char next = jsonString.charAt(i + 1);
                switch (next) {
                    case '"':
                        sb.append('"');
                        i++;
                        break;
                    case '\\':
                        sb.append('\\');
                        i++;
                        break;
                    case '/':
                        sb.append('/');
                        i++;
                        break;
                    case 'b':
                        sb.append('\b');
                        i++;
                        break;
                    case 'f':
                        sb.append('\f');
                        i++;
                        break;
                    case 'n':
                        sb.append('\n');
                        i++;
                        break;
                    case 'r':
                        sb.append('\r');
                        i++;
                        break;
                    case 't':
                        sb.append('\t');
                        i++;
                        break;
                    case 'u':
                        if (i + 5 < jsonString.length()) {
                            String hex = jsonString.substring(i + 2, i + 6);
                            try {
                                int codePoint = Integer.parseInt(hex, 16);
                                sb.append((char) codePoint);
                                i += 5;
                            } catch (NumberFormatException e) {
                                sb.append(c);
                            }
                        } else {
                            sb.append(c);
                        }
                        break;
                    default:
                        sb.append(c);
                        if (i + 1 < jsonString.length()) {
                            sb.append(next);
                            i++;
                        }
                        break;
                }
            } else {
                sb.append(c);
            }
        }

        return sb.toString();
    }
}
