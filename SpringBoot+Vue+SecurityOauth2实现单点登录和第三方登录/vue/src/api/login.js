import request from "@/util/request";
import qs from "qs";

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
