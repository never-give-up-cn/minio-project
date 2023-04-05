import request from "@/util/request";
import qs from "qs";

//获取token
export const getToken = usernamejson => {
    localStorage.clear()
    return request({
        method: "post",
        url: "/oauth/token?" + qs.stringify(usernamejson),
    })
}

export const getUser = () => {
    return request({
        method: "post",
        url: "/user/getUser"
    })
}
/*获取图片验证码*/
export const getCheckCodeSubmit = () => {
    return request({
        method:"post",
        url:"http://localhost:4000/checkcode/pic"
    });
}

/*获取邮箱验证码*/
export const getEmailCodeSubmit = (emailReceiver) => {
    return request.get("http://localhost:4000/checkcode/email/sendEmail/"+emailReceiver)
}
