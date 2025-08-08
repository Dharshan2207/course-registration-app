function showStudents(){
    fetch("http://localhost:8080/enrolled-students")
    .then((response) => response.json())
    .then((data) => {
        const studentsData = document.getElementById("courseBody")

        data.forEach(students => {
            const row = `<tr>
                <td>${students.name}</td>
                <td>${students.courseName}</td>
                <td>${students.emailId}</td>
            </tr>`

            studentsData.innerHTML += row;
        });
    })
}