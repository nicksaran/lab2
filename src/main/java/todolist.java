import java.util.ArrayList;
import java.util.Scanner;

public class todolist {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>();

        System.out.println("=== โปรแกรม To-Do List ===");
        System.out.println("พิมพ์คำสั่ง: add <งาน>, list, remove <หมายเลข>, exit");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("ออกจากโปรแกรม...");
                break;
            }

            // เพิ่มงานใหม่
            else if (input.toLowerCase().startsWith("add ")) {
                String task = input.substring(4).trim();
                if (!task.isEmpty()) {
                    tasks.add(task);
                    System.out.println("เพิ่มงาน: \"" + task + "\" เรียบร้อยแล้ว");
                } else {
                    System.out.println("❌ กรุณาระบุชื่องานหลังคำสั่ง add");
                }
            }

            // แสดงรายการทั้งหมด
            else if (input.equalsIgnoreCase("list")) {
                if (tasks.isEmpty()) {
                    System.out.println("ไม่มีงานในลิสต์");
                } else {
                    System.out.println("📋 รายการงานทั้งหมด:");
                    for (int i = 0; i < tasks.size(); i++) {
                        System.out.println((i + 1) + ". " + tasks.get(i));
                    }
                }
            }

            // ลบงานตามหมายเลข
            else if (input.toLowerCase().startsWith("remove ")) {
                try {
                    int index = Integer.parseInt(input.split(" ")[1]) - 1;
                    if (index >= 0 && index < tasks.size()) {
                        String removed = tasks.remove(index);
                        System.out.println("ลบงาน: \"" + removed + "\" สำเร็จแล้ว");
                    } else {
                        System.out.println("❌ หมายเลขงานไม่ถูกต้อง");
                    }
                } catch (Exception e) {
                    System.out.println("❌ รูปแบบคำสั่งไม่ถูกต้อง (ตัวอย่าง: remove 2)");
                }
            }

            // คำสั่งไม่ถูกต้อง
            else {
                System.out.println("❓ ไม่รู้จักคำสั่งนี้");
            }
        }

        scanner.close();
    }
}
