const base = {
    get() {
        return {
            url : "http://localhost:8080/springboot515/",
            name: "springboot515",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springboot515/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "摄影跟拍预定管理系统"
        } 
    }
}
export default base
