package io.github.shanky1409.utils.string;

public class StringUtils {

    private StringUtils() {}


    public static String capitalize(String str) {
        if (isBlank(str)) return str;
        int asciiCode = str.charAt(0);
        if (asciiCode >= 97 && asciiCode <= 122) {
            return (char) (asciiCode - 32) + str.substring(1);
        }
        return str;
    }

    public static String trimAndCapitalize(String str) {
        if (isBlank(str)) return str;
        return capitalize(str.trim());
    }

    public static boolean isBlank(String str) {
        if (isEmpty(str)) return true;
        for(int i=0;i<str.length();i++) {
            if (str.charAt(i) !=' ') return false;
        }
        return true;
    }

    public static boolean isNotBlank(String str) {
        return !isBlank(str);
    }

    public static boolean isEmpty(String str) {
        return (isNull(str) || str.isEmpty());
    }

    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }

    public static boolean isNull(String str) {
        return str==null;
    }

    public static String upperCase(String str) {
        return str == null ? null : str.toUpperCase();
    }

    public static String lowerCase(String str) {
        return str == null ? null : str.toLowerCase();
    }

    public static boolean isNumeric(String str) {
        if (isBlank(str)) return false;
        int strLen = str.length();
        for(int i=0;i<strLen;i++) {
            if (!Character.isDigit(str.charAt(i))) return false;
        }
        return true;
    }

    public static boolean isNumericSpace(String str) {
        if (isNull(str)) return false;
        int strLen = str.length();
        if (strLen == 0) return true;
        for(int i=0;i<strLen;i++) {
            char ch = str.charAt(i);
            if (ch != ' ' && !Character.isDigit(ch)) return false;
        }
        return true;
    }

    public static boolean equals(String s1, String s2) {
        if (s1==s2) return true;
        if (s1!=null && s2!=null) {
            if (s1.length()!=s2.length()) {
                return false;
            } else {
                return s1.equals(s2);
            }
        }
        else {
            return false;
        }
    }

    public static boolean equalsIgnoreCase(String s1, String s2) {
        if (s1==s2) return true;
        if (s1!=null && s2!=null) {
            String ls1=s1.toLowerCase();
            String ls2=s2.toLowerCase();
            if (ls1.length()!=ls2.length()) {
                return false;
            } else {
                return s1.equals(s2);
            }
        }
        else {
            return false;
        }
    }

    public static boolean trimEquals(String s1, String s2) {
        if (s1==s2) return true;
        if (s1!=null && s2!=null) {
            String ls1=s1.trim();
            String ls2=s2.trim();
            if (ls1.length()!=ls2.length()) {
                return false;
            } else {
                return s1.equals(s2);
            }
        }
        else {
            return false;
        }
    }

    public static boolean trimEqualsIgnoreCase(String s1, String s2) {
        if (s1==s2) return true;
        if (s1!=null && s2!=null) {
            String ls1=s1.trim().toLowerCase();
            String ls2=s2.trim().toLowerCase();
            if (ls1.length()!=ls2.length()) {
                return false;
            } else {
                return s1.equals(s2);
            }
        }
        else {
            return false;
        }
    }




}
