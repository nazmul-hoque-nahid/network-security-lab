class HashComparator {
    public static int countSameBits(String h1, String h2) {
        BigInteger hash1 = new BigInteger(h1, 16);
        BigInteger hash2 = new BigInteger(h2, 16);
        BigInteger diff = hash1.xor(hash2);
        int differentBits = diff.bitCount();
        int totalBits = h1.length() * 4;
        return totalBits - differentBits;
    }
    public static void main(String[] args) {
        //for MD5
            String h1="b8fb69bf1b4bb67b839d7a3d186be3f5";
            String h2="af4bab652a9c047a2c0ef63833a8f371";
        int same = countSameBits(h1, h2);
        int total = h1.length() * 4;
        System.out.println("Total bits: " + total);
        System.out.println("Same bits: " + same);
        System.out.println("Different bits: " + (total - same));
    }
}
