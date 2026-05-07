package scoremanager.main;

import java.util.HashMap;
import java.util.Map;

import bean.Student;
import bean.Teacher;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentCreateExecuteAction2 extends Action {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

        HttpSession session = req.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");

        Map<String, String> errors = new HashMap<>();

        // パラメータ取得
        String studentNo = req.getParameter("student_no");
        String name = req.getParameter("name");
        String classNum = req.getParameter("class_num");
        String entYearStr = req.getParameter("ent_year");
        String isAttendStr = req.getParameter("is_attend");

        int entYear = 0;
        boolean isAttend = false;

        // バリデーション
        if (studentNo == null || studentNo.isEmpty()) {
            errors.put("student_no", "学籍番号を入力してください");
        }

        if (name == null || name.isEmpty()) {
            errors.put("name", "名前を入力してください");
        }

        if (entYearStr != null && !entYearStr.isEmpty()) {
            entYear = Integer.parseInt(entYearStr);
        } else {
            errors.put("ent_year", "入学年度を入力してください");
        }

        if (isAttendStr != null) {
            isAttend = true;
        }

        // エラーがある場合 → 入力画面に戻す
        if (!errors.isEmpty()) {
            req.setAttribute("errors", errors);
            req.getRequestDispatcher("student_create.jsp").forward(req, res);
            return;
        }

        // Student作成
        Student student = new Student();
        student.setNo(studentNo); // ← 重要（setStudentNoじゃない！）
        student.setName(name);
        student.setClassNum(classNum);
        student.setEntYear(entYear);
        student.setAttend(isAttend);
        student.setSchool(teacher.getSchool());

        // DB登録
        StudentDao dao = new StudentDao();
        boolean result = dao.save(student);

        // 登録結果を渡す
        req.setAttribute("result", result);
        

        // 完了画面へ
        req.getRequestDispatcher("student_create_done.jsp").forward(req, res);
    }
}