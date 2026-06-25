

/*  Level 2
    Teil a)
    Gebe folgendes Muster mit durch Nutzung von Schleifen aus:

    *
    **
    ***
    ****
    *****

    Teil b)
    Gebe nun diese Zahlen aus

    1
    12
    123
    1234
    12345


*/
public class Aufgabe2
    {
        public static void main(String[] args)
            {
                //TEIL a)
                char sternArray[] = new char[5];

                for (int stern = 0; stern < sternArray.length; stern++) {
                    sternArray[stern] = '*';
                }
                for(int stern = 1; stern <= sternArray.length; stern++){
                    for(int j = 0; j < stern; j++) {
                        System.out.print(sternArray[j]);
                    }
                    System.out.println();
                }
                System.out.println();

                //TEIL b)

                int zahlenArray[] = {1,2,3,4,5};

                for(int zahl = 1; zahl <= zahlenArray.length; zahl++) {
                    for (int j = 0; j < zahl; j++){
                        System.out.print(zahlenArray[j]);

                    }
                    System.out.println();

                }
            }
    }
