function removeDOMNode() {
// 标题栏
let titleDom = document.getElementsByClassName("ytp-show-cards-title");
if(titleDom != null && titleDom != undefined && titleDom.length > 0)
{ console.log("run title remove"); titleDom[0].remove(); }

// 暂停出现的列表
let scroll_min = document.getElementsByClassName("ytp-scroll-min");
if(scroll_min != null && scroll_min != undefined && scroll_min.length > 0)
{ console.log("run scroll_min remove"); scroll_min[0].remove(); }

// 右下角YouTube图标
let youtubeicon = document.getElementsByClassName("ytp-youtube-button ytp-button yt-uix-sessionlink")
if(youtubeicon != null && youtubeicon != undefined && youtubeicon.length > 0)
{ console.log("run youtubeicon remove"); youtubeicon[0].remove(); }

// 右下角YouTube图标
let fullicon = document.getElementsByClassName("ytp-fullscreen-button")
if(fullicon != null && fullicon != undefined && fullicon.length > 0)
{ console.log("run fullicon remove"); fullicon[0].remove(); }

// 暂停出现的黑条
let pauseOverlay = document.getElementsByClassName("ytp-pause-overlay-container")
if(pauseOverlay != null && pauseOverlay != undefined && pauseOverlay.length > 0)
{ console.log("run pauseOverlay remove"); pauseOverlay[0].remove(); }

setInterval(function(){
let fullicon2 = document.getElementsByClassName("annotation annotation-type-custom iv-branding")
if (fullicon2 != null && fullicon2 != undefined && fullicon2.length > 0)
{ console.log("run fullicon2 remove"); fullicon2[0].remove(); }

else
{ console.log("run fullicon2 notfound!"); }

}, 100)
}
function pause(){

let btn = document.getElementsByClassName("ytp-play-button ytp-button")// ytp-play-button ytp-button
let playing = document.getElementsByClassName("playing-mode")//playing-mode 播放中的标志

if(playing != null && playing != undefined && playing.length > 0)
{
if(btn != null && btn != undefined && btn.length > 0)
{console.log("pause");btn[0].click();}

}

}
function play(){

let btn = document.getElementsByClassName("ytp-play-button ytp-button")// ytp-play-button ytp-button
let pause = document.getElementsByClassName("paused-mode")//paused-mode 暂停的标志

//if(pause != null && pause != undefined && pause.length > 0)
//{
if(btn != null && btn != undefined && btn.length > 0)
{console.log("play");btn[0].click();}

//}
}

removeDOMNode();
