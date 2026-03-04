package com.sa.inte;

import java.util.function.Consumer;

import com.sat.mods.Logins;

public class LoginsConsumer implements Consumer<Logins> {
	@Override
	public void accept(Logins t) {
		System.out.println(t.toString());
	}
}
