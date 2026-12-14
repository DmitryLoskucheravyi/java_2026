package com.education.ztu;

/**
 * Завдання 3: робота з StringBuilder.
 */
public class StringBuilderTasks {

    public static void main(String[] args) {
        int a = 4;
        int b = 36;

        // append(): збираємо три рядки виразів
        StringBuilder sb = new StringBuilder();
        sb.append(a).append(" + ").append(b).append(" = ").append(a + b).append('\n');
        sb.append(a).append(" - ").append(b).append(" = ").append(a - b).append('\n');
        sb.append(a).append(" * ").append(b).append(" = ").append(a * b);
        System.out.println("append():\n" + sb);

        // insert() + deleteCharAt(): вставляємо слово перед '=' і видаляємо сам символ
        StringBuilder byInsert = new StringBuilder(sb);
        for (int i = byInsert.indexOf("="); i != -1; i = byInsert.indexOf("=", i)) {
            byInsert.insert(i, "рівно");
            byInsert.deleteCharAt(i + "рівно".length());
        }
        System.out.println("\ninsert() + deleteCharAt():\n" + byInsert);

        // replace(): заміна діапазону символів одним викликом
        StringBuilder byReplace = new StringBuilder(sb);
        for (int i = byReplace.indexOf("="); i != -1; i = byReplace.indexOf("=", i)) {
            byReplace.replace(i, i + 1, "рівно");
        }
        System.out.println("\nreplace():\n" + byReplace);

        StringBuilder reversed = new StringBuilder(sb).reverse();
        System.out.println("\nreverse():\n" + reversed);

        System.out.println("\nДовжина: " + sb.length() + ", capacity: " + sb.capacity());

        StringBuilder empty = new StringBuilder();
        System.out.println("Порожній StringBuilder: length = " + empty.length() + ", capacity = " + empty.capacity());
        empty.append("12345678901234567");
        System.out.println("Після додавання 17 символів: length = " + empty.length()
                + ", capacity = " + empty.capacity() + " ((16 + 1) * 2)");
    }
}
