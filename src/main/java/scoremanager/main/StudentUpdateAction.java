package scoremanager.main;

import java.util.List;

import bean.Student;
import bean.Teacher;
import dao.ClassNumDao;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentUpdateAction extends Action {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

        // セッション
        HttpSession session = req.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");

        // ローカル変数
        String no = "";
        String name = "";
        int ent_year = 0;
        String class_num = "";
        boolean isAttend = false;

        Student student = new Student();
        StudentDao studentDao = new StudentDao();
        ClassNumDao classNumDao = new ClassNumDao();

        // パラメータ取得
        no = req.getParameter("no");

        // DBから取得
        student = studentDao.get(no);
        List<String> class_num_set = classNumDao.filter(teacher.getSchool());

        // データセット
        ent_year = student.getEntYear();
        name = student.getName();
        class_num = student.getClassNum();
        isAttend = student.isAttend();

        // リクエストにセット
        req.setAttribute("ent_year", ent_year);
        req.setAttribute("no", no);
        req.setAttribute("name", name);
        req.setAttribute("class_num", class_num);
        req.setAttribute("class_num_set", class_num_set);
        req.setAttribute("is_attend", isAttend);

        // フォワード
        req.getRequestDispatcher("student_update.jsp").forward(req, res);
    }
}