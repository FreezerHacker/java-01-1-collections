package duplicates;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
        ArrayList<Month> months = new ArrayList<>();

        months.add( new Month("January") );
        months.add( new Month("February") );
        months.add( new Month("March") );
        months.add( new Month("April") );
        months.add( new Month("May") );
        months.add( new Month("June") );
        months.add( new Month("July") );
        months.add( new Month("September") );
        months.add( new Month("September") );
        months.add( new Month("September") );
        months.add( new Month("October") );
        months.add( new Month("November") );
        months.add( new Month("December") );
        months.add( new Month("December") );
        months.add(7, new Month("August") );


        Set<Month> newmonthshashet = new HashSet<>(months);
        System.out.println(newmonthshashet);

        for (Month month : newmonthshashet) {
            System.out.println(newmonthshashet);
        }



        Iterator<Month> it = newmonthshashet.iterator();
        while (it.hasNext()) {
            Month element = it.next();
            System.out.println(element);
        }
    }


    }

