class Solution {
    public String[] solution(String[] str_list) {

        for (int i = 0; i < str_list.length; i++) {

            // l이 먼저 나온 경우
            if (str_list[i].equals("l")) {

                String[] answer = new String[i];

                for (int j = 0; j < i; j++) {
                    answer[j] = str_list[j];
                }

                return answer;
            }

            // r이 먼저 나온 경우
            if (str_list[i].equals("r")) {

                String[] answer = new String[str_list.length - i - 1];

                for (int j = i + 1; j < str_list.length; j++) {
                    answer[j - i - 1] = str_list[j];
                }

                return answer;
            }
        }

        // l이나 r이 없는 경우
        return new String[]{};
    }
}