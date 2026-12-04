package com.leetcode.problems.topic.epam.question;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeMap;

class LongestSubString{

	static Set<Character> cache = new HashSet<>();
	public static void main(String []args)
	{
//	  String input = "abcabcbb";
	  String input = "pwwkew";
	  StringBuilder str = new StringBuilder();

	  TreeMap<Integer, String> map  = new TreeMap<>(Comparator.reverseOrder());
	  for (int i = 0; i < input.length()-1; i++)
	  {
          Character ch = input.charAt(i);
          if (cache.contains(ch))
			{
			  map.put(str.length(), str.toString());
			  str = new StringBuilder();
			  str = str.append(input.charAt(i));
			}
			else
			{
                cache.add(input.charAt(i));
			str.append(input.charAt(i));
			}
	  }

	System.out.println("LargsetSubsstring in input "+ map.firstEntry().getValue());
	}
}