function addStory() {

    let username = document.getElementById("username").value;
    let story = document.getElementById("story").value;

    if(username === "" || story === ""){
        alert("Please fill all fields");
        return;
    }

    let storyList = document.getElementById("storyList");

    let div = document.createElement("div");
    div.className = "story-card";

    div.innerHTML = `
        <h3>${username}</h3>
        <p>${story}</p>
    `;

    storyList.prepend(div);

    document.getElementById("username").value = "";
    document.getElementById("story").value = "";
}

document.getElementById("imageUpload").addEventListener("change", function(event){

    let file = event.target.files[0];

    if(file){

        let reader = new FileReader();

        reader.onload = function(e){

            let img = document.createElement("img");
            img.src = e.target.result;

            document.getElementById("imageContainer").appendChild(img);
        }

        reader.readAsDataURL(file);
    }
});