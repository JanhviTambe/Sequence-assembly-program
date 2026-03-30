import java.util.*;

public class SequenceAssembly {
	
	static int findOverlap(String seq1, String seq2) {
		int maxOverlap = Math.min(seq1.length(), seq2.length());
		for (int len = maxOverlap; len >= 1; len--) {
			String endofSeq1 = seq1.substring(seq1.length() - len);
			String startofSeq2 = seq2.substring(0, len);
			if (endofSeq1.equals(startofSeq2)) {
				return len;
			}
		}
		return 0;
	}
	
	static String mergeTwo(String seq1, String seq2, int overlapLen) {
		return seq1 + seq2.substring(overlapLen);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter number of sequences: ");
		int n = sc.nextInt();
		sc.nextLine();
		
		String[] sequences = new String[n];
		for (int i = 0; i < n; i++) {
			System.out.print("Enter sequence " + (i + 1) + ": ");
			sequences[i] = sc.nextLine().toUpperCase();
		}
		
		boolean[] skip = new boolean[n];
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if (i != j && !skip[i] && !skip[j]) {
					if (sequences[j].contains(sequences[i])) {
						skip[i] = true;
					}
				}
			}
		}
		
		List<String> seqList = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			if (!skip[i]) seqList.add(sequences[i]);
		}
		
		while (seqList.size() > 1) {
			int bestI = 0, bestJ = 1, bestOverlap = -1;
			
			for (int i = 0; i < seqList.size(); i++) {
				for (int j = 0; j < seqList.size(); j++) {
					if (i != j) {
						int ov = findOverlap(seqList.get(i), seqList.get(j));
						if (ov > bestOverlap) {
							bestOverlap = ov;
							bestI = i;
							bestJ = j;
						}
					}
				}
			}
			
			String s1 = seqList.get(bestI);
			String s2 = seqList.get(bestJ);
			String merged;
			
			if (bestOverlap == 0) {
				merged = s1 + s2;
			}
			else {
				merged = mergeTwo(s1, s2, bestOverlap);
			}
			
			if (bestI > bestJ) {
				seqList.remove(bestI);
				seqList.remove(bestJ);
			}
			else {
				seqList.remove(bestJ);
				seqList.remove(bestI);
			}
			seqList.add(merged);
		}
		
		String finalResult = seqList.get(0);
		
		System.out.println("\n========== FINAL ASSEMBLED SEQUENCE ==========");
		System.out.println(finalResult);
		System.out.println("Total Length: " + finalResult.length());
		
		System.out.println("\n========== VISUAL ASSEMBLY ==========");
		printVisual(sequences, skip, finalResult);
		
		sc.close();
	}
	
	static void printVisual(String[] original, boolean[] skip, String assembled) {
		for (int i = 0; i < original.length; i++) {
			if (skip[i]) continue;
			int pos = assembled.indexOf(original[i]);
			StringBuilder line = new StringBuilder();
			for (int s = 0; s < pos; s++) line.append(' ');
			line.append(original[i]);
			System.out.println("Seq" + (i + 1) + ": " + line);
		}
		System.out.println("Final: " + assembled);
	}

}
