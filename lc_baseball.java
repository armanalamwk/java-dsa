int[] scores = new int[operations.length];
        int index = 0;

        for (String op : operations) {
            switch (op) {
                case "+":
                    scores[index] = scores[index - 1] + scores[index - 2];
                    index++;
                    break;
                case "D":
                    scores[index] = scores[index - 1] * 2;
                    index++;
                    break;
                case "C":
                    index--;
                    break;
                default:
                    scores[index] = Integer.parseInt(op);
                    index++;
                    break;
            }
        }

        int totalSum = 0;
        for (int i = 0; i < index; i++) {
            totalSum += scores[i];
        }

        return totalSum;
