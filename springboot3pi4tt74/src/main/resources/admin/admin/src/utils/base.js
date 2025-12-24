const base = {
    get() {
        return {
            url : "http://localhost:8080/springboot3pi4tt74/",
            name: "springboot3pi4tt74",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springboot3pi4tt74/front/h5/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "基于springboot的扶贫助农系统及其小程序的实现"
        } 
    }
}
export default base
