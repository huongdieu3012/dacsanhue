function toggleChat(){const b=document.getElementById('chatBox');
 b.style.display=b.style.display==='flex'?'none':'flex';}
function quickAsk(text){document.getElementById('chatText').value=text;sendChat();}
async function sendChat(){const input=document.getElementById('chatText');const text=input.value.trim();if(!text)return;
 const box=document.getElementById('chatMsgs');
 box.innerHTML+='<div class="me"></div>';box.lastChild.textContent=text;input.value='';
 const res=await fetch(CTX+'/chat',{method:'POST',
  headers:{'Content-Type':'application/x-www-form-urlencoded'},
  body:'message='+encodeURIComponent(text)});
 const data=await res.json();
 box.innerHTML+='<div class="bot"></div>';box.lastChild.textContent=data.reply;
 box.scrollTop=box.scrollHeight;}

let lastAdminId=0;
async function pollChat(){if(!document.getElementById('chatMsgs'))return;try{
 const res=await fetch(CTX+'/chat?after='+lastAdminId);
 const list=await res.json();const box=document.getElementById('chatMsgs');
 list.forEach(m=>{lastAdminId=Math.max(lastAdminId,m.id);
  box.innerHTML+='<div class="bot"></div>';
  box.lastChild.textContent='Admin: '+m.message;});
 if(list.length)box.scrollTop=box.scrollHeight;
}catch(e){}}
setInterval(pollChat,5000);pollChat();
