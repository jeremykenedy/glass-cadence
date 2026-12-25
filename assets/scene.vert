attribute vec4 path;
uniform float t,columns,rhythm,palette;
uniform vec2 resolution;
varying mediump vec4 coords,lighting;
varying mediump vec3 tint,accent;
void main(){
    float x=(path.z+.5)/columns;
    float s=(path.z+path.x)/columns;
    float a=path.w*6.283185;
    float p=x*11.-t*.74;
    float rise=.46+.15*sin(p)+.084*cos(2.1*p+t*.54)+.075*sin(25.*x+t*.61);
    float solo=.43+.23*sin(a+t*(.49+path.w))+.09*cos(a*14.-t*.82);
    float h=.05+.86*mix(solo,rise+.06*sin(a+t*.61),rhythm);
    float shine=sin(x*6.+t*.82);
    float rnd=.5+.5*cos(a*5.-t*.53);
    tint=mix(vec3(.011,.10,.70),vec3(.015,.72,1.),rnd);
    accent=vec3(.44,.94,1.);
    if(palette>.5){
        tint=mix(vec3(.245,.14,.62),vec3(.26,.94,.78),rnd);
        accent=vec3(1.,.82,.91);
    }
    if(palette>1.5){
        tint=mix(vec3(.46,.038,.32),vec3(.98,.40,.083),rnd);
        accent=vec3(1.,.86,.5);
    }
    float width=resolution.x/(resolution.y*columns);
    coords=vec4(path.x,path.y-.19,h,width);
    lighting=vec4(shine,rnd,.57+.43*sin(a+t*.87),.16*cos(a+1.2*t));
    gl_Position=vec4(2.*s-1.,2.*path.y-1.,0.,1.);
}
