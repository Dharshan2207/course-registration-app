function showCourses(){
    fetch("http://localhost:8080/courses")
    .then((response) => response.json())
    .then((courses) => {
        const dataTable = document.getElementById("courseBody");

        courses.forEach(course => {
            const row = `<tr>
            <td> ${course.courseId} </td>
            <td> ${course.courseName} </td>
            <td> ${course.trainer} </td>
            <td> ${course.courseDuration} </td>
            
            </tr>`



            dataTable.innerHTML += row;
        });
    });


}