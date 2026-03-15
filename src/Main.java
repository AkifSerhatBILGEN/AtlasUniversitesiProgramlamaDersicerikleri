import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        University uni = new University();
        Faculty fac = new Faculty();
        Lesson les = new Lesson();
        Student std = new Student("Serhat", 123);
        String uniName;
        String facName;
        String studentName;
        int studentNumber;
        String newStudentName;
        String lesson;
        String noteName;
        int notes;
        boolean running = true;
        String facultyName;
        String newlessonName;
        while (running) {
            System.out.println("\n--- Menü ---");
            System.out.println("1. Üniversite oluştur");
            System.out.println("2 Üniveriste Adı Güncelleme");
            System.out.println("3. Fakülte ekle");
            System.out.println("4 fakülte sil");
            System.out.println("6. Ders Ekle");
            System.out.println("7. Ders Adını Güncelle");
            System.out.println("8. Ders Sil");
            System.out.println("9.Öğrenci Ekle");
            System.out.println("10. Öğrenci Sil");
            System.out.println("11.Not Ekle");
            System.out.println("12. Not Sil");
            System.out.println("13. Bilgileri Listele");
            System.out.println("14. Çıkış");
            System.out.print("Seçiminiz: ");

            int secim = sc.nextInt();
            sc.nextLine(); // buffer temizleme

            switch (secim) {
                case 1:
                    System.out.print("Üniversite adı: ");
                    uniName= sc.nextLine();
                    uni.CreateUniversity(uniName);
                    System.out.println("Yeni ünivesite => " + uniName + " oluşturuldu.");
                    break;
                case 2:
                    System.out.println("Lütfen Yeni üniversite adını giriniz.");
                    uniName=sc.nextLine();
                    uni.renameUniversity(uniName);
                    System.out.println("Üniversite ismi güncellendi");
                    break;
                case 3:
                    System.out.println("Eklemek istediğiniz fakülte adını giriniz.");
                    facName=sc.nextLine();
                    uni.AddFaculty(facName);
                    System.out.println("Fakülte eklenmiştir.");
                    break;
                case 4:
                    System.out.println("Üniversiteye bağlı fakülteler aşağıdaki gibidir. Lütfen silmek istediğinizin adını giriniz.");
                    String faculty=sc.nextLine();
                    for(Faculty f:uni.GetFacultyies())
                    {
                        if (f.GetName()==faculty)
                            uni.RemoveFaculty(f);
                    }
                case 6:
                    System.out.println("Lütfen Dersi eklemek istediğini fakülte adını yazınız.");
                     facultyName=sc.nextLine();
                    for (Faculty f:uni.GetFacultyies())
                    {
                        if(f.GetName()==facultyName)
                        {
                            System.out.println("Lütfen Yeni Eklenecek ders ismini giriniz.");
                            String newLesson=sc.nextLine();
                            f.AddLesson(new Lesson(newLesson));
                            System.out.println("Ders Eklenmiştir.");
                            break;
                        }
                    }
                    System.out.println("İlgili Fakülte bulunamamıştır.");
                    break;
                case 7:
                    System.out.println("Lütfen Dersi eklemek istediğini fakülte adını yazınız.");
                     facultyName=sc.nextLine();
                    for (Faculty f:uni.GetFacultyies())
                    {
                        if(f.GetName()==facultyName)
                        {
                            System.out.println("Lütfen Güncellenecek ders ismini giriniz.");
                            lesson=sc.nextLine();
                            System.out.println("Lütfen Yeni Ders ismini giriniz.");
                            newlessonName=sc.nextLine();
                            f.SetLessons(lesson,newlessonName);
                            System.out.println("Ders Güncellenmiştir.");
                            break;
                        }
                    }
                    System.out.println("İlgili Fakülte veya ders bulunamamıştır.");
                    break;
                case 8:
                    System.out.println("Lütfen Dersi Silmek istediğini fakülte adını yazınız.");
                    facultyName=sc.nextLine();
                    for (Faculty f:uni.GetFacultyies())
                    {
                        if(f.GetName()==facultyName)
                        {
                            System.out.println("Lütfen Silmek istediğiniz ders ismini giriniz.");
                            lesson=sc.nextLine();
                            f.RemoveLesson(lesson);
                            System.out.println("Ders Silinmiştir.");
                            break;
                        }
                    }
                    System.out.println("İlgili Fakülte veya ders bulunamamıştır.");
                    break;

                case 9:

                    System.out.println("Lütfen Öğrenciyi eklemek istediğini fakülte adını yazınız.");
                    facultyName=sc.nextLine();
                    for (Faculty f:uni.GetFacultyies())
                    {
                        if(f.GetName()==facultyName)
                        {
                            System.out.println("Lütfen öğrenci eklenecek ders ismini giriniz.");
                            lesson=sc.nextLine();
                            for (Lesson l:f.GetLessons())
                            {
                                if(l.GetLessonName()==lesson)
                                {
                                    System.out.println("lütfen Öğrenci adını giriniz");
                                    studentName=sc.nextLine();
                                    System.out.println("Lütfen öğrenci Numarasını giribiz.");
                                    studentNumber=sc.nextInt();
                                    l.AddStudent(new Student(studentName,studentNumber));
                                    System.out.println("Öğrenci Eklenmiştir.");
                            }}
                            break;
                        }
                    }
                    System.out.println("İlgili Fakülte veya ders bulunamamıştır.");
                    break;

                case 10:
                    System.out.println("Lütfen Öğrenciyi silmek istediğini fakülte adını yazınız.");
                    facultyName=sc.nextLine();
                    for (Faculty f:uni.GetFacultyies())
                    {
                        if(f.GetName()==facultyName)
                        {
                            System.out.println("Lütfen öğrenci silinecek ders ismini giriniz.");
                            lesson=sc.nextLine();
                            for (Lesson l:f.GetLessons())
                            {
                                if(l.GetLessonName()==lesson)
                                {
                                    System.out.println("lütfen Öğrenci numarasını giriniz");
                                    studentNumber=sc.nextInt();
                                    l.RemoveStudent(studentNumber);
                                    System.out.println("Öğrenci Eklenmiştir.");
                                }}
                            break;
                        }
                    }
                    System.out.println("İlgili Fakülte veya ders bulunamamıştır.");
                    break;
                case 11:
                    System.out.println("Lütfen not eklemek istediğini fakülte adını yazınız.");
                    facultyName=sc.nextLine();
                    for (Faculty f:uni.GetFacultyies())
                    {
                        if(f.GetName()==facultyName)
                        {
                            System.out.println("Lütfen not eklenecek ders ismini giriniz.");
                            lesson=sc.nextLine();
                            for (Lesson l:f.GetLessons())
                            {
                                if(l.GetLessonName()==lesson)
                                {
                                    System.out.println("Lütfen öğrenci Numarasını giribiz.");
                                    studentNumber=sc.nextInt();
                                    for(Student s:l.GetStudent())
                                    {
                                        System.out.println("Lütfen eklenecek Not Adını Giriniz");
                                        noteName=sc.nextLine();
                                        System.out.println("Lütfen öğrencinin notunu Giriniz");
                                        notes=sc.nextInt();
                                        s.AddNotes(new Note(noteName,notes));
                                        System.out.println("Not başarılı bir şekilde eklenmiştir.");
                                    }

                                }}
                            break;
                        }
                    }
                    System.out.println("İlgili Fakülte veya ders bulunamamıştır.");
                    break;
                case 12:
                    System.out.println("Lütfen not Silmek istediğini fakülte adını yazınız.");
                    facultyName=sc.nextLine();
                    for (Faculty f:uni.GetFacultyies())
                    {
                        if(f.GetName()==facultyName)
                        {
                            System.out.println("Lütfen not Silinecek ders ismini giriniz.");
                            lesson=sc.nextLine();
                            for (Lesson l:f.GetLessons())
                            {
                                if(l.GetLessonName()==lesson)
                                {
                                    System.out.println("Lütfen öğrenci Numarasını giribiz.");
                                    studentNumber=sc.nextInt();
                                    for(Student s:l.GetStudent())
                                    {
                                        System.out.println("Lütfen eklenecek Not Adını Giriniz");
                                        noteName=sc.nextLine();

                                        s.removeNote(noteName);
                                        System.out.println("Not başarılı bir şekilde Silinmiştir.");
                                    }

                                }}
                            break;
                        }
                    }
                    System.out.println("İlgili Fakülte veya ders bulunamamıştır.");
                    break;
                case 13:
                    uni.PrintUniversity();
                    break;
                    /// /////////////
                case 14:
                    running = false;
                    System.out.println("Sistem: Programdan çıkılıyor...");
                    break;
                default:
                    System.out.println("Geçersiz seçim, tekrar deneyin.");
            }
        }

        sc.close();
    }
}
