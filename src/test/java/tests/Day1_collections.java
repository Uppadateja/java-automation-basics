package tests;

import java.util.HashMap;
import java.util.Map;

public class Day1_collections {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<String, Integer> tr = new HashMap<>();

		tr.put("TC01", 1);
		tr.put("TC02", 0);
		tr.put("TC03", 1);
		
		for(String trk : tr.keySet()) {
			if(tr.get(trk)==0) {
				System.out.println(trk);
			}
		}
		
	}

}
