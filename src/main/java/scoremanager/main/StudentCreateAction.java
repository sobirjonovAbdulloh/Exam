package scoremanager.main;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bean.Teacher;
import dao.ClassNumDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentCreateAction extends Action {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

        HttpSession session = req.getSession(); // セッション
        Teacher teacher = (Teacher) session.getAttribute("user");

        // ローカル変数の指定
        ClassNumDao classNumDao = new ClassNumDao(); // クラス番号Daoを初期化
        LocalDate todaysDate = LocalDate.now(); // 現在日付
        int year = todaysDate.getYear(); // 現在の年

        // DBからデータ取得
        List<String> list = classNumDao.filter(teacher.getSchool());

        // 入学年度リスト作成
        List<Integer> entYearSet = new ArrayList<>();
        for (int i = year - 10; i < year + 11; i++) {
            entYearSet.add(i);
        }

        // リクエストにセット
        req.setAttribute("class_num_set", list);
        req.setAttribute("ent_year_set", entYearSet);

        // JSPへフォワード
        req.getRequestDispatcher("student_create.jsp").forward(req, res);
    }
}