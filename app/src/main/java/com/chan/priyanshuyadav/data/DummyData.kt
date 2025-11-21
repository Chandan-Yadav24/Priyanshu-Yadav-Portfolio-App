package com.chan.priyanshuyadav.data

import com.chan.priyanshuyadav.R
import com.chan.priyanshuyadav.data.model.*

object DummyData {

    val experiences = listOf(
        Experience(
            role = "Store Manager",
            company = "Chauhan Store",
            location = "Baudi",
            period = "09/2015 - 05/2019",
            details = listOf(
                "Motivate and coach employees to meet service, sales, and repair goals.",
                "Create and modify employee schedules with service levels in mind.",
                "Recruit and hire top mechanics, service advisors, and sales people.",
                "Maintain logs and reports of services performed, profit, and budgets."
            )
        ),
        Experience(
            role = "Store Manager",
            company = "Vimal Vine Shop",
            location = "Khampur",
            period = "09/2018 - 01/2022",
            details = listOf(
                "Answered customer questions and resolved service issues promptly.",
                "Diagnosed customer issues by asking probing questions.",
                "Ordered supplies and maintained inventory at optimal levels.",
                "Coordinated equipment repairs and maintenance."
            )
        )
    )

    val educationList  = listOf(
        Education(
            degree = "10th (U.P. Board)",
            institution = "Raj School, Jaunpur",
            year = "2019"

        ),
        Education(
            degree = "12th (U.P. Board)",
            institution = "Raj School, Jaunpur",
            year = "2021"
        ),
        Education(
            degree = "FYB",
            institution = "Raj College, Jaunpur",
            year = "2022"
        )
    )

    val highlights = listOf(
        Highlight("Results-oriented", "Achieved high success rate in all projects."),
        Highlight("Revenue generation", "Increased company revenue by 30% in one year."),
        Highlight("Business development", "Developed new partnerships and clients."),
        Highlight("Effective marketing", "Created and implemented successful campaigns."),
        Highlight("Organizational capacity", "Managed multiple teams efficiently."),
        Highlight("Ability to motivate staff", "Encouraged and inspired team members."),
        Highlight("Resistance to stress", "Remained calm and effective under pressure."),
        Highlight("Good manners", "Maintained professionalism in all situations.")
    )

    val hobbies = listOf(
        Hobby(
            "Watching YouTube Shorts",
            "Exploring trending short-form videos daily",
            R.drawable.ic_youtube
        ),
        Hobby(
            "Making Short Videos",
            "Creating engaging short clips for social media",
            R.drawable.ic_video
        )
    )
}