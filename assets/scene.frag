precision mediump float;
uniform highp float brightness,reflections;
varying vec4 coords,lighting;
varying vec3 tint,accent;
float flare(float d){
    return .001/(.001+d*d);
}
void main(){
    float x=coords.x;
    float y=abs(coords.y);
    float w=coords.w;
    float h=coords.z+.13*w*(x-.5);
    float side=smoothstep(.758,.787,x);
    h-=side*(x-.77)*.53*w;
    float v=y/h;
    float top=(h-y)/w;
    float edge=min(x,.95-x);
    float lamp=lighting.x;
    vec3 sky=vec3(.004,.008,.026)+accent*.030*(1.-y)*(1.-y);
    sky+=.09*accent*flare((y-h)*.56)*smoothstep(0.,.35,edge);
    float facet=.5+.5*lamp;
    float plane=.03+.15*(1.-x)+.2*facet+.23*v*v;
    float fade=clamp(1.-v,0.,1.);
    float stripe=flare(x-.15-.54*fade-lighting.w);
    float ray=flare(x+.78*v-.88+lighting.w);
    float prism=.43*flare(x-.69)+.19*flare(x-.116)+.27*flare(x-.89);
    float refraction=.34*ray+.28*stripe+.62*flare(v-.45-.44*lamp-.032*x);
    vec3 body=tint*(plane+prism+.34*refraction);
    body*=1.-side*.56;
    body+=accent*(.21*refraction+.27*flare(x-.74)+.22*flare(x-.047));
    body+=tint*.16*flare(top*.18-.16);
    body+=.21*accent*flare(y-.12+.16*lamp);
    float bevel=min(abs(x-.77),abs(edge));
    body+=accent*flare(1.4*bevel)*(.21+.64*lighting.z);
    vec3 crown=mix(tint,accent,.38+.36*facet);
    body=mix(body,crown,smoothstep(-.02,.025,.13-top));
    body+=accent*(.76*flare(top)+.52*flare(top-.13));
    body+=vec3(1.)*flare(x-.77)*flare(top*.26)*lighting.z;
    vec3 c=mix(sky,body,smoothstep(.0,.026,edge)*smoothstep(-.02,.02,top));
    c+=accent*flare(y*2.)*(.1+.38*lighting.z);
    if(coords.y<0.){
        float gloss=reflections*pow(max(0.,1.-y*5.25),2.);
        c=mix(vec3(.002,.006,.024),c,gloss*.67);
    }
    gl_FragColor=vec4(c*brightness,1.);
}
