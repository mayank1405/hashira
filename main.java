import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.math.BigInteger;

public class RootsConverter {

    // Convert number string in given base to decimal BigInteger
    public static BigInteger baseToDecimal(String value, int base) {
        // Using BigInteger constructor with radix supports base 2 to 36
        return new BigInteger(value, base);
    }

    public static void main(String[] args) {
        try {
            // Read JSON from file "input.json"
            ObjectMapper mapper = new ObjectMapper();
            JsonNode rootNode = mapper.readTree(new File("input.json"));

            JsonNode keysNode = rootNode.get("keys");
            int n = keysNode.get("n").asInt();
            int k = keysNode.get("k").asInt();

            System.out.println("n = " + n + ", k = " + k);

            for (int i = 1; i <= n; i++) {
                JsonNode rootEntry = rootNode.get(String.valueOf(i));
                if (rootEntry == null) continue;

                String baseStr = rootEntry.get("base").asText();
                String valueStr = rootEntry.get("value").asText();

                int base = Integer.parseInt(baseStr);

                BigInteger decimalValue = baseToDecimal(valueStr, base);

                System.out.println("Root " + i + ": base=" + base + ", value=" + valueStr + " => decimal=" + decimalValue.toString());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
