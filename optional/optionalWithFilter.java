package optional;

import java.util.Optional;

public class optionalWithFilter {

	public static void main(String[] args) {
		
		
		Optional<String> optional = Optional.ofNullable("ShubhamG");
		
		optional.filter(num->{
			int length=num.length();
			boolean re=(length%2)==0? true:false;
			return re;
		}).ifPresent(num ->System.out.println(num));
	}
}
