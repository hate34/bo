package com.charcustom.size;

public enum BodySize {
	SMALL,
	MEDIUM,
	BIG;

	public static BodySize fromString(String s) {
		return switch (s.toLowerCase()) {
			case "small", "s" -> SMALL;
			case "medium", "m" -> MEDIUM;
			case "big", "large", "b", "l" -> BIG;
			default -> MEDIUM;
		};
	}
}
