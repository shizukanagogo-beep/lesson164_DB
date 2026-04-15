package com.example.demo.schemas;

/*仕様では定数名は日本語だったので日本語のラベルを付けてますが
 * 結局コードの中では使ってないです。 ラベルでの値の受け渡しは
 * あまり推奨されないとgeminiも言っていたし、jsonで返す時に
 * 変換するのも面倒くさそうだったので*/
public enum Status {
	WAITING("未着手"),
	PROGRESS("進行中"),
	DONE("完了");
	
	private final String label;
	private Status(String label) {
		this.label=label;
	}
}
