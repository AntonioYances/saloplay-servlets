package com.saloplay.web;

import com.saloplay.dao.SportDao;
import com.saloplay.model.Sport;


import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class SportServlet extends HttpServlet {

    private final SportDao sportDao = new SportDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String action = req.getParameter("action");

        if (action == null) action = "list";

        try {

            switch (action) {

                case "new" -> {

                    req.setAttribute("sport", null);

                    req.getRequestDispatcher("/WEB-INF/views/sport-form.jsp").forward(req, resp);

                }

                case "edit" -> {

                    int id = Integer.parseInt(req.getParameter("id"));

                    Sport sport = sportDao.findById(id);

                    req.setAttribute("sport", sport);

                    req.getRequestDispatcher("/WEB-INF/views/sport-form.jsp").forward(req, resp);

                }

                case "delete" -> {

                    int id = Integer.parseInt(req.getParameter("id"));

                    sportDao.delete(id);

                    resp.sendRedirect(req.getContextPath() + "/sports");

                }

                default -> {

                    List<Sport> sports = sportDao.findAll();

                    req.setAttribute("sports", sports);

                    req.getRequestDispatcher("/WEB-INF/views/sports-list.jsp").forward(req, resp);

                }

            }

        } catch (SQLException e) {

            throw new ServletException("Error consultando deportes (BD): " + e.getMessage(), e);

        }

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String idStr = req.getParameter("id");

        String name = req.getParameter("name");

        if (name == null || name.trim().isEmpty()) {

            req.setAttribute("error", "El nombre es obligatorio.");

            req.setAttribute("sport", null);

            req.getRequestDispatcher("/WEB-INF/views/sport-form.jsp").forward(req, resp);

            return;

        }

        try {

            if (idStr == null || idStr.isBlank()) {

                sportDao.create(name.trim());

            } else {

                sportDao.update(Integer.parseInt(idStr), name.trim());

            }

            resp.sendRedirect(req.getContextPath() + "/sports");

        } catch (SQLException e) {

            throw new ServletException("Error guardando deporte (BD): " + e.getMessage(), e);

        }

    }
}
