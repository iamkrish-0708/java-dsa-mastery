package leetcode;

import java.util.ArrayDeque;

public class LC71_SimplifyPath {

    public String simplifyPath(String path) {
        ArrayDeque<String> st = new ArrayDeque<>();

        StringBuilder sb = new StringBuilder();

        String[] fileNames = path.split("/");
        for (String name : fileNames) {
            int index = 0;
            int dotCount = 0;
            while (index < name.length()) {
                char ch = name.charAt(index);
                if (ch != '.') {
                    st.push(name);
                    break;
                } else {
                    dotCount++;
                }
                if (dotCount > 2) {
                    st.push(name);
                    break;
                }
                index++;
            }
            if (dotCount == 2 && name.length() == 2 && !st.isEmpty()) {
                st.pop();
            }
        }
        if (st.isEmpty()) {
            return "/";
        }
        while (!st.isEmpty()) {
            sb.insert(0, "/" + st.pop());
        }

        return sb.toString();
    }

    public String simplifyPathClean(String path) {
        ArrayDeque<String> st = new ArrayDeque<>();

        for (String name : path.split("/")) {
            if (name.isEmpty() || name.equals(".")) {
                continue;
            } else if (name.equals("..")) {
                if (!st.isEmpty()) {
                    st.pop();
                }
            } else {
                st.push(name);
            }
        }

        if (st.isEmpty()) {
            return "/";
        }

        StringBuilder sb = new StringBuilder();
        while (!st.isEmpty()) {
            sb.append('/').append(st.pollLast());
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        LC71_SimplifyPath sol = new LC71_SimplifyPath();
        String[] tests = {
            "/home/",
            "/home//foo/",
            "/home/user/Documents/../Pictures",
            "/../",
            "/.../a/../b/c/../d/./"
        };
        String[] expected = {
            "/home",
            "/home/foo",
            "/home/user/Pictures",
            "/",
            "/.../b/d"
        };
        for (int i = 0; i < tests.length; i++) {
            String res1 = sol.simplifyPath(tests[i]);
            String res2 = sol.simplifyPathClean(tests[i]);
            System.out.println("Test " + (i + 1) + ": " + tests[i] + " -> " + res1 + " | clean: " + res2 + " (Expected: " + expected[i] + ")");
        }
    }
}
