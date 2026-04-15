package com.example.demo.form;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import com.example.demo.schemas.Status;

import lombok.Data;


/* AIにコード見てもらったら、入力用のフィールドと値を保持する用のフィールドは
 * 別で作った方がいいとアドバイスを貰ったので。
 * 多分swaggerの仕様もそういう意味だったのだろうと思うし*/
 
@Data
public class TodoWithoutId {
	@NotBlank(message="空のタイトル")
private String title;
private Status status;
	@Size(max=50,message="もうちょい短く")
private String details;
}
