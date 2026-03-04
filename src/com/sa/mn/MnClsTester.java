package com.sa.mn;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.sa.dbut.DbUtilCls;
import com.sa.inte.LoginsConsumer;
import com.sat.mods.Logins;

public class MnClsTester {
	static DbUtilCls cls = new DbUtilCls();

	public static void main(String[] args) {
		Stream<Logins> strLogins = cls.retLogins().stream();
		Function<Logins, Integer> funf=(i)->i.getUsername().length();
		var bb=strLogins.map(funf).collect(Collectors.summarizingInt(n->n));
//		System.out.println(bb.getMax());
//		System.out.println(bb.getMin());
		System.out.println(bb.getAverage());
		

	}
	
	public static void methTen(Stream<Logins> strLogins) {
		//		select * from logins limit 2;
//		strLogins.limit(2).forEach(System.out::println);
//		 select * from logins order by username desc limit 2;
		Comparator<Logins> comp=(i,j)->j.getUsername().compareTo(i.getUsername());
		strLogins.sorted(comp).limit(2).forEach(System.out::println);
		//		select * from logins where username in (select username from logins where username in ('tabassum','sirish'));
		Predicate<Logins> predf=(i)->i.getUsername().equals("tabassum")||i.getUsername().equals("sirish");
		strLogins.filter(predf).forEach(System.out::println);
//		select length(username) as a from logins;
		Function<Logins, Integer> funf=(i)->i.getUsername().length();
		strLogins.map(funf).forEach(System.out::println);
		//		select sum(length(username)) as a from logins;
		var aa=strLogins.map(funf).collect(Collectors.summarizingInt(i->i));
		System.out.println(aa.getSum());
	}
	

	public static void methNine(Stream<Logins> strLogins) {
		// select * from logins where username in ('hamid','kamal','robert');
		Predicate<Logins> predNew = i -> {
			return i.getUsername().equals("hamid") || i.getUsername().equals("kamal")
					|| i.getUsername().equals("robert");
		};
		strLogins.filter(predNew).forEach(new Consumer<Logins>() {
			@Override
			public void accept(Logins t) {
				System.out.println(t.getUsername() + "\t" + t.getPassword());
			}
		});
		Function<Logins, String> funa=(i)->i.getUsername()+"\t"+i.getPassword();
		strLogins.filter(predNew).map(funa).forEach(System.out::println);
	}

	public static void methEight(Stream<Logins> strLogins) {
		// select password from logins where username='hamid';
		strLogins.filter(i -> i.getUsername().equals("hamid")).map(n -> n.getPassword()).forEach(System.out::println);
		Predicate<Logins> pred = i -> i.getUsername().equals("hamid");
		Function<Logins, String> funa = (i) -> i.getPassword();
		strLogins.filter(pred).map(funa).forEach(System.out::println);
	}

	public static void methSeven(Stream<Logins> strLogins) {
		// select upper(username) from logins;
		strLogins.map(n -> n.getUsername().toUpperCase()).forEach(System.out::println);
		Function<Logins, String> funa = x -> x.getUsername().toUpperCase();
//		strLogins.map(funa).forEach(System.out::println);
	}

	public static void methSix(Stream<Logins> strLogins) {
		// select * from logins where username like ('k%');
		Predicate<Logins> predb = (i) -> i.getUsername().startsWith("k");
		strLogins.filter(predb).forEach(System.out::println);
	}

	public static void methFive(Stream<Logins> strLogins) {
		// select * from logins order by username desc;
		Comparator<Logins> comp = (a, b) -> b.getUsername().compareTo(a.getUsername());
		strLogins.sorted(comp).forEach(System.out::println);
	}

	public static void methFour(Stream<Logins> strLogins) {
		strLogins.forEach(System.out::println);
	}

	public static void methThree(Stream<Logins> strLogins) {
		Consumer<Logins> conc = (i) -> System.out.println(i.toString());
		strLogins.forEach(conc);
	}

	public static void methTwo(Stream<Logins> strLogins) { // select * from logins
		Consumer<Logins> conb = new Consumer<Logins>() {
			@Override
			public void accept(Logins t) {
				System.out.println(t.toString());
			}
		};
		strLogins.forEach(conb);
	}

	public static void methOne(Stream<Logins> strLogins) {
		LoginsConsumer cona = new LoginsConsumer();
		strLogins.forEach(cona);
	}
}
