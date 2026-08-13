class typingspeed {
    String o;
    String t;
    int match = 0;
    char ch, ch1;
    int mismatchPos = -1;
    float accuracy;

    void checktypingaccuracy(String original, String typed) {
        o = original;
        t = typed;
        int len = Math.min(o.length(), t.length());

        for (int i = 0; i < len; i++) {
            if (o.charAt(i) == t.charAt(i)) {
                match++;
            } else if (mismatchPos == -1) {
                mismatchPos = i;
                ch = o.charAt(i);
                ch1 = t.charAt(i);
            }
        }
        accuracy = ((float) match / o.length()) * 100;  // cast BEFORE dividing
    }

    void display() {
        StringBuilder result = new StringBuilder();
        result.append("Matched: ").append(match).append("/").append(o.length())
              .append(" | Accuracy: ").append(accuracy).append("%");

        if (mismatchPos != -1) {
            result.append(" | First Mismatch at position ").append(mismatchPos)
                  .append(": '").append(ch).append("' vs '").append(ch1).append("'");
        } else {
            result.append(" | No Mismatches");
        }
        System.out.println(result);
    }
}

public class Accurary_Checker1 {
    public static void main(String[] args) {
        typingspeed ts = new typingspeed();
        ts.checktypingaccuracy("hello world", "hello worlt");
        ts.display();
    }
}